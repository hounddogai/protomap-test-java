package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a fallback nexus segment and its current status. */
public final class FallbackNexusSegment {
    private final String code;
    private final String name;
    private final double score;
    private final double amount;
    private final boolean approved;
    private final int capacity;
    private final String locale;
    private final int windowDays;
    private final String segment;
    private FallbackNexusSegmentStatus status;

    public FallbackNexusSegment(
            String code,
            String name,
            double score,
            double amount,
            boolean approved,
            int capacity,
            String locale,
            int windowDays,
            String segment,
            FallbackNexusSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.amount = amount;
        this.approved = approved;
        this.capacity = capacity;
        this.locale = locale;
        this.windowDays = windowDays;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLocale() {
        return locale;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getSegment() {
        return segment;
    }

    public FallbackNexusSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackNexusSegmentStatus status) {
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

    public boolean canMoveTo(FallbackNexusSegmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FallbackNexusSegmentStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == FallbackNexusSegmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackNexusSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback nexus segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedVolume() {
        return Math.round((amount - (double) windowDays) * 100.0) / 100.0;
    }

    public FallbackNexusSegment copy() {
        return new FallbackNexusSegment(
                code,
                name,
                score,
                amount,
                approved,
                capacity,
                locale,
                windowDays,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
