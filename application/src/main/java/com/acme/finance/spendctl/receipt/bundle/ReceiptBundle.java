package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a receipt bundle and its current status. */
public final class ReceiptBundle {
    private final String code;
    private final String label;
    private final String region;
    private final String country;
    private final boolean visible;
    private final double amount;
    private ReceiptBundleStatus status;

    public ReceiptBundle(
            String code,
            String label,
            String region,
            String country,
            boolean visible,
            double amount,
            ReceiptBundleStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.country = country;
        this.visible = visible;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getRegion() {
        return region;
    }

    public String getCountry() {
        return country;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getAmount() {
        return amount;
    }

    public ReceiptBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptBundleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ReceiptBundleStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ReceiptBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return amount;
    }

    public ReceiptBundle copy() {
        return new ReceiptBundle(code, label, region, country, visible, amount, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
