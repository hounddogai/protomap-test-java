package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.text.Text;

/** A vendor spend summary as the vendor spend team keeps it. */
public final class VendorSpendSummary {
    private final String code;
    private String name;
    private int expiresAt;
    private final double amount;
    private final double ratio;
    private double threshold;
    private final String locale;
    private String segment;
    private final String costCenter;
    private final String entityCode;
    private VendorSpendSummaryStatus status;

    public VendorSpendSummary(
            String code,
            String name,
            int expiresAt,
            double amount,
            double ratio,
            double threshold,
            String locale,
            String segment,
            String costCenter,
            String entityCode,
            VendorSpendSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.amount = amount;
        this.ratio = ratio;
        this.threshold = threshold;
        this.locale = locale;
        this.segment = segment;
        this.costCenter = costCenter;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getAmount() {
        return amount;
    }

    public double getRatio() {
        return ratio;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getLocale() {
        return locale;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public VendorSpendSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendSummaryStatus status) {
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

    public boolean canMoveTo(VendorSpendSummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == VendorSpendSummaryStatus.SUSPENDED || next == VendorSpendSummaryStatus.CLOSED;
            }
            case PENDING -> {
                return next == VendorSpendSummaryStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == VendorSpendSummaryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedTotal() {
        return Math.round(((double) expiresAt - threshold) * 100.0) / 100.0;
    }

    public VendorSpendSummary copy() {
        return new VendorSpendSummary(
                code,
                name,
                expiresAt,
                amount,
                ratio,
                threshold,
                locale,
                segment,
                costCenter,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
