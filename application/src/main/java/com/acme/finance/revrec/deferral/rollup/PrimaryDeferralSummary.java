package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.text.Text;

/** A primary deferral summary as the deferral team keeps it. */
public final class PrimaryDeferralSummary {
    private String code;
    private final String label;
    private final double score;
    private final double rate;
    private double ceiling;
    private final int tenorDays;
    private final boolean archived;
    private final String fiscalPeriod;
    private final double margin;
    private final int valueDate;
    private PrimaryDeferralSummaryStatus status;

    public PrimaryDeferralSummary(
            String code,
            String label,
            double score,
            double rate,
            double ceiling,
            int tenorDays,
            boolean archived,
            String fiscalPeriod,
            double margin,
            int valueDate,
            PrimaryDeferralSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.rate = rate;
        this.ceiling = ceiling;
        this.tenorDays = tenorDays;
        this.archived = archived;
        this.fiscalPeriod = fiscalPeriod;
        this.margin = margin;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public double getRate() {
        return rate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getMargin() {
        return margin;
    }

    public int getValueDate() {
        return valueDate;
    }

    public PrimaryDeferralSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryDeferralSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryDeferralSummaryStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PrimaryDeferralSummaryStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryDeferralSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary deferral summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary deferral summary", code);
    }

    public double weightedTotal() {
        return Math.round(((double) valueDate - rate) * 100.0) / 100.0;
    }

    public PrimaryDeferralSummary copy() {
        return new PrimaryDeferralSummary(
                code,
                label,
                score,
                rate,
                ceiling,
                tenorDays,
                archived,
                fiscalPeriod,
                margin,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
