package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.text.Text;

/** A tiered purchase card score as the purchase card team keeps it. */
public final class TieredPurchaseCardScore {
    private final String code;
    private final String label;
    private final String externalRef;
    private final int retries;
    private int endsAt;
    private final String unit;
    private final double taxRate;
    private final String segment;
    private final double interestRate;
    private final int valueDate;
    private final String country;
    private TieredPurchaseCardScoreStatus status;

    public TieredPurchaseCardScore(
            String code,
            String label,
            String externalRef,
            int retries,
            int endsAt,
            String unit,
            double taxRate,
            String segment,
            double interestRate,
            int valueDate,
            String country,
            TieredPurchaseCardScoreStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.retries = retries;
        this.endsAt = endsAt;
        this.unit = unit;
        this.taxRate = taxRate;
        this.segment = segment;
        this.interestRate = interestRate;
        this.valueDate = valueDate;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getRetries() {
        return retries;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getUnit() {
        return unit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSegment() {
        return segment;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getCountry() {
        return country;
    }

    public TieredPurchaseCardScoreStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPurchaseCardScoreStatus status) {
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

    public boolean canMoveTo(TieredPurchaseCardScoreStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TieredPurchaseCardScoreStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == TieredPurchaseCardScoreStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == TieredPurchaseCardScoreStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TieredPurchaseCardScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered purchase card score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netExposure() {
        return Math.round(((double) retries - (double) endsAt) * 100.0) / 100.0;
    }

    public TieredPurchaseCardScore copy() {
        return new TieredPurchaseCardScore(
                code,
                label,
                externalRef,
                retries,
                endsAt,
                unit,
                taxRate,
                segment,
                interestRate,
                valueDate,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
