package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.text.Text;

/** A billing preference as the billing team keeps it. */
public final class BillingPreference {
    private final String code;
    private String label;
    private double rate;
    private String reviewer;
    private int valueDate;
    private final int sequence;
    private double threshold;
    private final int priority;
    private final double amount;
    private final double score;
    private BillingPreferenceStatus status;

    public BillingPreference(
            String code,
            String label,
            double rate,
            String reviewer,
            int valueDate,
            int sequence,
            double threshold,
            int priority,
            double amount,
            double score,
            BillingPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.reviewer = reviewer;
        this.valueDate = valueDate;
        this.sequence = sequence;
        this.threshold = threshold;
        this.priority = priority;
        this.amount = amount;
        this.score = score;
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

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getSequence() {
        return sequence;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public int getPriority() {
        return priority;
    }

    public double getAmount() {
        return amount;
    }

    public double getScore() {
        return score;
    }

    public BillingPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(BillingPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == BillingPreferenceStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round(((double) sequence - (double) valueDate) * 100.0) / 100.0;
    }

    public BillingPreference copy() {
        return new BillingPreference(
                code,
                label,
                rate,
                reviewer,
                valueDate,
                sequence,
                threshold,
                priority,
                amount,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
