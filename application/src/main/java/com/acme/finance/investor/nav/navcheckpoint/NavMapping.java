package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.text.Text;

/** A nav mapping as the nav team keeps it. */
public final class NavMapping {
    private final String code;
    private final String title;
    private int revision;
    private final int priority;
    private final String checksum;
    private int endsAt;
    private final double weight;
    private final int graceDays;
    private final String segment;
    private final double fxRate;
    private NavMappingStatus status;

    public NavMapping(
            String code,
            String title,
            int revision,
            int priority,
            String checksum,
            int endsAt,
            double weight,
            int graceDays,
            String segment,
            double fxRate,
            NavMappingStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.priority = priority;
        this.checksum = checksum;
        this.endsAt = endsAt;
        this.weight = weight;
        this.graceDays = graceDays;
        this.segment = segment;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getPriority() {
        return priority;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getWeight() {
        return weight;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSegment() {
        return segment;
    }

    public double getFxRate() {
        return fxRate;
    }

    public NavMappingStatus getStatus() {
        return status;
    }

    public void setStatus(NavMappingStatus status) {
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

    public boolean canMoveTo(NavMappingStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == NavMappingStatus.SUSPENDED || next == NavMappingStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == NavMappingStatus.SUSPENDED || next == NavMappingStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == NavMappingStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(NavMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "nav mapping", code);
    }

    public double netLoad() {
        return Math.round(((double) revision + (double) endsAt) * 100.0) / 100.0;
    }

    public NavMapping copy() {
        return new NavMapping(
                code,
                title,
                revision,
                priority,
                checksum,
                endsAt,
                weight,
                graceDays,
                segment,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
