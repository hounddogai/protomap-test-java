package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.text.Text;

/** The record of a tax return forecast and its current status. */
public final class TaxReturnForecast {
    private final String code;
    private final String title;
    private final String label;
    private final boolean approved;
    private final double discount;
    private final double maximum;
    private final double minimum;
    private final double threshold;
    private final double ceiling;
    private final int quantity;
    private final String region;
    private TaxReturnForecastStatus status;

    public TaxReturnForecast(
            String code,
            String title,
            String label,
            boolean approved,
            double discount,
            double maximum,
            double minimum,
            double threshold,
            double ceiling,
            int quantity,
            String region,
            TaxReturnForecastStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.approved = approved;
        this.discount = discount;
        this.maximum = maximum;
        this.minimum = minimum;
        this.threshold = threshold;
        this.ceiling = ceiling;
        this.quantity = quantity;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getDiscount() {
        return discount;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getRegion() {
        return region;
    }

    public TaxReturnForecastStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "tax return forecast", code);
    }

    public double projectedVolume() {
        return Math.round((maximum - (double) quantity) * 100.0) / 100.0;
    }

    public TaxReturnForecast copy() {
        return new TaxReturnForecast(
                code,
                title,
                label,
                approved,
                discount,
                maximum,
                minimum,
                threshold,
                ceiling,
                quantity,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
