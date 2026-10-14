package com.acme.finance.leasing.amortization.snapshot;

import com.acme.finance.kit.text.Text;

/** The record of a amortization snapshot and its current status. */
public final class AmortizationSnapshot {
    private final String code;
    private final String label;
    private final String channel;
    private final double discount;
    private final int sequence;
    private AmortizationSnapshotStatus status;

    public AmortizationSnapshot(
            String code,
            String label,
            String channel,
            double discount,
            int sequence,
            AmortizationSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.discount = discount;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public double getDiscount() {
        return discount;
    }

    public int getSequence() {
        return sequence;
    }

    public AmortizationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationSnapshotStatus status) {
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

    public boolean canMoveTo(AmortizationSnapshotStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == AmortizationSnapshotStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AmortizationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round((discount - (double) sequence) * 100.0) / 100.0;
    }

    public AmortizationSnapshot copy() {
        return new AmortizationSnapshot(code, label, channel, discount, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
