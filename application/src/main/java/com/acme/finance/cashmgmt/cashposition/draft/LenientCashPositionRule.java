package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.text.Text;

/** The record of a lenient cash position rule and its current status. */
public final class LenientCashPositionRule {
    private final String code;
    private String title;
    private String segment;
    private final String unit;
    private final String region;
    private double amount;
    private LenientCashPositionRuleStatus status;

    public LenientCashPositionRule(
            String code,
            String title,
            String segment,
            String unit,
            String region,
            double amount,
            LenientCashPositionRuleStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.unit = unit;
        this.region = region;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getUnit() {
        return unit;
    }

    public String getRegion() {
        return region;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LenientCashPositionRuleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCashPositionRuleStatus status) {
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

    public boolean canMoveTo(LenientCashPositionRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LenientCashPositionRuleStatus.VALIDATED || next == LenientCashPositionRuleStatus.PUBLISHED;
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

    public void moveTo(LenientCashPositionRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient cash position rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return amount;
    }

    public LenientCashPositionRule copy() {
        return new LenientCashPositionRule(code, title, segment, unit, region, amount, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
