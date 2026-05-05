package com.fic.mobile_app_base_compose

import com.fic.mobile_app_base_compose.viewmodel.EventDetailItem
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
@Composable
fun EventCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(dimensionResource(id = R.dimen.padding_large)),
        shape = RoundedCornerShape(dimensionResource(id = R.dimen.card_corner_radius)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column {
            Image(
                painter = painterResource(id = R.drawable.imagen_evento),
                contentDescription = stringResource(id = R.string.desc_image_banner),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(id = R.dimen.image_banner_height))
            )

            Column(
                modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_large))
            ) {
                Text(
                    text = stringResource(id = R.string.label_event_category),
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.labelSmall
                )

                Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_small)))

                Text(
                    text = stringResource(id = R.string.label_event_title),
                    fontWeight = FontWeight.ExtraBold,
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_medium)))

                EventDetailItem(
                    icon = Icons.Default.DateRange,
                    text = stringResource(id = R.string.label_event_date),
                    contentDescription = stringResource(id = R.string.desc_icon_date)
                )

                EventDetailItem(
                    icon = Icons.Default.LocationOn,
                    text = stringResource(id = R.string.label_event_location),
                    contentDescription = stringResource(id = R.string.desc_icon_location)
                )

                Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_medium)))

                Divider(modifier = Modifier.padding(vertical = dimensionResource(id = R.dimen.padding_small)))

                Text(
                    text = stringResource(id = R.string.label_event_price),
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(top = dimensionResource(id = R.dimen.padding_small))
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewEventCard() {
    MaterialTheme {
        EventCard()
    }
}