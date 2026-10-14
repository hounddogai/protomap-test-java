package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.text.Text;

/** The record of a consolidation manifest and its current status. */
public final class ConsolidationManifest {
    private final String code;
    private final String title;
    private int startsAt;
    private final int tenorDays;
    private final double maximum;
    private final String segment;
    private final double cost;
    private ConsolidationManifestStatus status;

    public ConsolidationManifest(
            String code,
            String title,
            int startsAt,
            int tenorDays,
            double maximum,
            String segment,
            double cost,
            ConsolidationManifestStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.tenorDays = tenorDays;
        this.maximum = maximum;
        this.segment = segment;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getSegment() {
        return segment;
    }

    public double getCost() {
        return cost;
    }

    public ConsolidationManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationManifestStatus status) {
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

    public boolean canMoveTo(ConsolidationManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ConsolidationManifestStatus.REJECTED;
            }
            case APPROVED -> {
                return next == ConsolidationManifestStatus.REJECTED || next == ConsolidationManifestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ConsolidationManifestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveLoad() {
        return Math.round((double) tenorDays * cost * 100.0) / 100.0;
    }

    public ConsolidationManifest copy() {
        return new ConsolidationManifest(code, title, startsAt, tenorDays, maximum, segment, cost, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
