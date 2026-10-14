package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.text.Text;

/** One global scenario variance, with what the planners need to act on it. */
public final class GlobalScenarioVariance {
    private final String code;
    private String label;
    private final boolean pinned;
    private final String reviewer;
    private String currency;
    private int startsAt;
    private final double taxRate;
    private final double interestRate;
    private final String unit;
    private final double maximum;
    private GlobalScenarioVarianceStatus status;

    public GlobalScenarioVariance(
            String code,
            String label,
            boolean pinned,
            String reviewer,
            String currency,
            int startsAt,
            double taxRate,
            double interestRate,
            String unit,
            double maximum,
            GlobalScenarioVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.reviewer = reviewer;
        this.currency = currency;
        this.startsAt = startsAt;
        this.taxRate = taxRate;
        this.interestRate = interestRate;
        this.unit = unit;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getUnit() {
        return unit;
    }

    public double getMaximum() {
        return maximum;
    }

    public GlobalScenarioVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalScenarioVarianceStatus status) {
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

    public boolean canMoveTo(GlobalScenarioVarianceStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == GlobalScenarioVarianceStatus.REOPENED;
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
                return next == GlobalScenarioVarianceStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(GlobalScenarioVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global scenario variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedTotal() {
        return Math.round((double) startsAt * interestRate * 100.0) / 100.0;
    }

    public GlobalScenarioVariance copy() {
        return new GlobalScenarioVariance(
                code,
                label,
                pinned,
                reviewer,
                currency,
                startsAt,
                taxRate,
                interestRate,
                unit,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
