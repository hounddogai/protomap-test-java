package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;

/** A regional withholding rule. Its code is unique within a tenant. */
public final class RegionalWithholdingRule {
    private final String code;
    private final String name;
    private final String notes;
    private final double minimum;
    private final int limit;
    private final String entityCode;
    private int endsAt;
    private final int bookingDate;
    private final String segment;
    private final double taxRate;
    private final double ceiling;
    private RegionalWithholdingRuleStatus status;

    public RegionalWithholdingRule(
            String code,
            String name,
            String notes,
            double minimum,
            int limit,
            String entityCode,
            int endsAt,
            int bookingDate,
            String segment,
            double taxRate,
            double ceiling,
            RegionalWithholdingRuleStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.minimum = minimum;
        this.limit = limit;
        this.entityCode = entityCode;
        this.endsAt = endsAt;
        this.bookingDate = bookingDate;
        this.segment = segment;
        this.taxRate = taxRate;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getLimit() {
        return limit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSegment() {
        return segment;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public RegionalWithholdingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalWithholdingRuleStatus status) {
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

    public boolean canMoveTo(RegionalWithholdingRuleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RegionalWithholdingRuleStatus.REOPENED;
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
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == RegionalWithholdingRuleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RegionalWithholdingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional withholding rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedExposure() {
        return Math.round((double) limit * (double) bookingDate * 100.0) / 100.0;
    }

    public RegionalWithholdingRule copy() {
        return new RegionalWithholdingRule(
                code,
                name,
                notes,
                minimum,
                limit,
                entityCode,
                endsAt,
                bookingDate,
                segment,
                taxRate,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
