package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A distribution tier as the distribution team keeps it. */
public final class DistributionTier {
    private final String code;
    private final String title;
    private final String currency;
    private final String channel;
    private final List<String> tags;
    private final int quantity;
    private final double floorValue;
    private DistributionTierStatus status;

    public DistributionTier(
            String code,
            String title,
            String currency,
            String channel,
            List<String> tags,
            int quantity,
            double floorValue,
            DistributionTierStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.channel = channel;
        this.tags = tags;
        this.quantity = quantity;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public String getChannel() {
        return channel;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public DistributionTierStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DistributionTierStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DistributionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round((floorValue + (double) quantity) * 100.0) / 100.0;
    }

    public DistributionTier copy() {
        return new DistributionTier(code, title, currency, channel, tags, quantity, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
