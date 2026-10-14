package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a strict sweep proposal and its current status. */
public final class StrictSweepProposal {
    private final String code;
    private final String title;
    private final String channel;
    private final double maximum;
    private final String reviewer;
    private StrictSweepProposalStatus status;

    public StrictSweepProposal(
            String code,
            String title,
            String channel,
            double maximum,
            String reviewer,
            StrictSweepProposalStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.maximum = maximum;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChannel() {
        return channel;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getReviewer() {
        return reviewer;
    }

    public StrictSweepProposalStatus getStatus() {
        return status;
    }

    public void setStatus(StrictSweepProposalStatus status) {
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

    public boolean canMoveTo(StrictSweepProposalStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictSweepProposalStatus.RUNNING;
            }
            case QUEUED -> {
                return next == StrictSweepProposalStatus.RUNNING || next == StrictSweepProposalStatus.DONE;
            }
            case RUNNING -> {
                return next == StrictSweepProposalStatus.DONE || next == StrictSweepProposalStatus.FAILED;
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

    public void moveTo(StrictSweepProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict sweep proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return maximum;
    }

    public StrictSweepProposal copy() {
        return new StrictSweepProposal(code, title, channel, maximum, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
