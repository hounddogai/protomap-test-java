package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.text.Text;

/** One withholding exception, with what the planners need to act on it. */
public final class WithholdingException {
    private final String code;
    private String label;
    private final int tenorDays;
    private double weight;
    private final double ratio;
    private final double score;
    private final int capacity;
    private String notes;
    private final double amount;
    private String source;
    private WithholdingExceptionStatus status;

    public WithholdingException(
            String code,
            String label,
            int tenorDays,
            double weight,
            double ratio,
            double score,
            int capacity,
            String notes,
            double amount,
            String source,
            WithholdingExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.weight = weight;
        this.ratio = ratio;
        this.score = score;
        this.capacity = capacity;
        this.notes = notes;
        this.amount = amount;
        this.source = source;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getRatio() {
        return ratio;
    }

    public double getScore() {
        return score;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getAmount() {
        return amount;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public WithholdingExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingExceptionStatus status) {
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

    public boolean canMoveTo(WithholdingExceptionStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == WithholdingExceptionStatus.READY || next == WithholdingExceptionStatus.DRAINING;
            }
            case READY -> {
                return next == WithholdingExceptionStatus.DRAINING || next == WithholdingExceptionStatus.STOPPED;
            }
            case DRAINING -> {
                return next == WithholdingExceptionStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round(score * amount * 100.0) / 100.0;
    }

    public WithholdingException copy() {
        return new WithholdingException(
                code,
                label,
                tenorDays,
                weight,
                ratio,
                score,
                capacity,
                notes,
                amount,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
