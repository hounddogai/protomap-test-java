package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.text.Text;

/** The record of a sweep group and its current status. */
public final class SweepGroup {
    private final String code;
    private String title;
    private double margin;
    private int startsAt;
    private final int batchSize;
    private String ledgerCode;
    private final int createdAt;
    private final int windowDays;
    private final double score;
    private String segment;
    private final double amount;
    private SweepGroupStatus status;

    public SweepGroup(
            String code,
            String title,
            double margin,
            int startsAt,
            int batchSize,
            String ledgerCode,
            int createdAt,
            int windowDays,
            double score,
            String segment,
            double amount,
            SweepGroupStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.startsAt = startsAt;
        this.batchSize = batchSize;
        this.ledgerCode = ledgerCode;
        this.createdAt = createdAt;
        this.windowDays = windowDays;
        this.score = score;
        this.segment = segment;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getScore() {
        return score;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getAmount() {
        return amount;
    }

    public SweepGroupStatus getStatus() {
        return status;
    }

    public void setStatus(SweepGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepGroupStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SweepGroupStatus.COMPLETED || next == SweepGroupStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == SweepGroupStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == SweepGroupStatus.COMPLETED || next == SweepGroupStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == SweepGroupStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SweepGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round(margin * amount * 100.0) / 100.0;
    }

    public SweepGroup copy() {
        return new SweepGroup(
                code,
                title,
                margin,
                startsAt,
                batchSize,
                ledgerCode,
                createdAt,
                windowDays,
                score,
                segment,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
