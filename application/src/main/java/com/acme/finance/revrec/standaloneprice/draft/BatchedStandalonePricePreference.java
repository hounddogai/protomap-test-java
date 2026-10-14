package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.text.Text;

/** One batched standalone price preference, with what the planners need to act on it. */
public final class BatchedStandalonePricePreference {
    private final String code;
    private final String label;
    private final double maximum;
    private final int sequence;
    private final int windowDays;
    private final double amount;
    private BatchedStandalonePricePreferenceStatus status;

    public BatchedStandalonePricePreference(
            String code,
            String label,
            double maximum,
            int sequence,
            int windowDays,
            double amount,
            BatchedStandalonePricePreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.sequence = sequence;
        this.windowDays = windowDays;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getSequence() {
        return sequence;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getAmount() {
        return amount;
    }

    public BatchedStandalonePricePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedStandalonePricePreferenceStatus status) {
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

    public boolean canMoveTo(BatchedStandalonePricePreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == BatchedStandalonePricePreferenceStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == BatchedStandalonePricePreferenceStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedStandalonePricePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched standalone price preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) windowDays - amount) * 100.0) / 100.0;
    }

    public BatchedStandalonePricePreference copy() {
        return new BatchedStandalonePricePreference(code, label, maximum, sequence, windowDays, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
