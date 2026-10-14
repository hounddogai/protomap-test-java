package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.text.Text;

/** A deferral record as the deferral team keeps it. */
public final class DeferralRecord {
    private final String code;
    private final String label;
    private final double rate;
    private final String counterparty;
    private final String channel;
    private final boolean pinned;
    private final double weight;
    private DeferralRecordStatus status;

    public DeferralRecord(
            String code,
            String label,
            double rate,
            String counterparty,
            String channel,
            boolean pinned,
            double weight,
            DeferralRecordStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.counterparty = counterparty;
        this.channel = channel;
        this.pinned = pinned;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getWeight() {
        return weight;
    }

    public DeferralRecordStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DeferralRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == DeferralRecordStatus.REJECTED || next == DeferralRecordStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == DeferralRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DeferralRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round(weight * rate * 100.0) / 100.0;
    }

    public DeferralRecord copy() {
        return new DeferralRecord(code, label, rate, counterparty, channel, pinned, weight, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
