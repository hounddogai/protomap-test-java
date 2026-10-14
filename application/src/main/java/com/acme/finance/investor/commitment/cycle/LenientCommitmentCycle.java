package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a lenient commitment cycle and its current status. */
public final class LenientCommitmentCycle {
    private final String code;
    private final String title;
    private final String segment;
    private final boolean visible;
    private final String currency;
    private final String reviewer;
    private final double fxRate;
    private final String region;
    private final String ownerId;
    private final String counterparty;
    private LenientCommitmentCycleStatus status;

    public LenientCommitmentCycle(
            String code,
            String title,
            String segment,
            boolean visible,
            String currency,
            String reviewer,
            double fxRate,
            String region,
            String ownerId,
            String counterparty,
            LenientCommitmentCycleStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.visible = visible;
        this.currency = currency;
        this.reviewer = reviewer;
        this.fxRate = fxRate;
        this.region = region;
        this.ownerId = ownerId;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCurrency() {
        return currency;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getRegion() {
        return region;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public LenientCommitmentCycleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCommitmentCycleStatus status) {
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

    public boolean canMoveTo(LenientCommitmentCycleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LenientCommitmentCycleStatus.WARMING || next == LenientCommitmentCycleStatus.READY;
            }
            case WARMING -> {
                return next == LenientCommitmentCycleStatus.READY || next == LenientCommitmentCycleStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == LenientCommitmentCycleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LenientCommitmentCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient commitment cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return fxRate;
    }

    public LenientCommitmentCycle copy() {
        return new LenientCommitmentCycle(
                code,
                title,
                segment,
                visible,
                currency,
                reviewer,
                fxRate,
                region,
                ownerId,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
