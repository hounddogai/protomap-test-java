package com.acme.finance.investor.commitment.window;

import com.acme.finance.kit.text.Text;

/** The record of a commitment window and its current status. */
public final class CommitmentWindow {
    private String code;
    private final String name;
    private String checksum;
    private final double rate;
    private final boolean pinned;
    private final String fiscalPeriod;
    private final int sequence;
    private CommitmentWindowStatus status;

    public CommitmentWindow(
            String code,
            String name,
            String checksum,
            double rate,
            boolean pinned,
            String fiscalPeriod,
            int sequence,
            CommitmentWindowStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.rate = rate;
        this.pinned = pinned;
        this.fiscalPeriod = fiscalPeriod;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getRate() {
        return rate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getSequence() {
        return sequence;
    }

    public CommitmentWindowStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentWindowStatus status) {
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

    public boolean canMoveTo(CommitmentWindowStatus next) {
        switch (status) {
            case NEW -> {
                return next == CommitmentWindowStatus.DONE;
            }
            case QUEUED -> {
                return next == CommitmentWindowStatus.FAILED;
            }
            case RUNNING -> {
                return next == CommitmentWindowStatus.DONE;
            }
            case DONE -> {
                return next == CommitmentWindowStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) sequence + rate) * 100.0) / 100.0;
    }

    public CommitmentWindow copy() {
        return new CommitmentWindow(code, name, checksum, rate, pinned, fiscalPeriod, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
