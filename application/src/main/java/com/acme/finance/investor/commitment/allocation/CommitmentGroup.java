package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.text.Text;

/** A commitment group as the commitment team keeps it. */
public final class CommitmentGroup {
    private String code;
    private final String name;
    private final boolean archived;
    private int startsAt;
    private int windowDays;
    private final double taxRate;
    private String segment;
    private final boolean active;
    private CommitmentGroupStatus status;

    public CommitmentGroup(
            String code,
            String name,
            boolean archived,
            int startsAt,
            int windowDays,
            double taxRate,
            String segment,
            boolean active,
            CommitmentGroupStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.startsAt = startsAt;
        this.windowDays = windowDays;
        this.taxRate = taxRate;
        this.segment = segment;
        this.active = active;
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

    public boolean isArchived() {
        return archived;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public boolean isActive() {
        return active;
    }

    public CommitmentGroupStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentGroupStatus status) {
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

    public boolean canMoveTo(CommitmentGroupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CommitmentGroupStatus.RESOLVED || next == CommitmentGroupStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CommitmentGroupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netExposure() {
        return Math.round((taxRate + (double) startsAt) * 100.0) / 100.0;
    }

    public CommitmentGroup copy() {
        return new CommitmentGroup(code, name, archived, startsAt, windowDays, taxRate, segment, active, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
