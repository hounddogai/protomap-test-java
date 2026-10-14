package com.acme.finance.revrec.billing.slot;

import com.acme.finance.kit.text.Text;

/** The record of a billing slot and its current status. */
public final class BillingSlot {
    private final String code;
    private final String label;
    private final String region;
    private final String ledgerCode;
    private final String locale;
    private final String reviewer;
    private final String summary;
    private final int valueDate;
    private final int retries;
    private final double taxRate;
    private BillingSlotStatus status;

    public BillingSlot(
            String code,
            String label,
            String region,
            String ledgerCode,
            String locale,
            String reviewer,
            String summary,
            int valueDate,
            int retries,
            double taxRate,
            BillingSlotStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.ledgerCode = ledgerCode;
        this.locale = locale;
        this.reviewer = reviewer;
        this.summary = summary;
        this.valueDate = valueDate;
        this.retries = retries;
        this.taxRate = taxRate;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getLocale() {
        return locale;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSummary() {
        return summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getRetries() {
        return retries;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public BillingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(BillingSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingSlotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == BillingSlotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == BillingSlotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BillingSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "billing slot", code);
    }

    public double adjustedValue() {
        return Math.round(taxRate * (double) retries * 100.0) / 100.0;
    }

    public BillingSlot copy() {
        return new BillingSlot(
                code,
                label,
                region,
                ledgerCode,
                locale,
                reviewer,
                summary,
                valueDate,
                retries,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
