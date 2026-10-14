package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.text.Text;

/** A allocation cycle as the allocation team keeps it. */
public final class AllocationCycle {
    private final String code;
    private String title;
    private int startsAt;
    private final double exposure;
    private double fxRate;
    private String name;
    private String summary;
    private final String checksum;
    private final int priority;
    private final int attempts;
    private AllocationCycleStatus status;

    public AllocationCycle(
            String code,
            String title,
            int startsAt,
            double exposure,
            double fxRate,
            String name,
            String summary,
            String checksum,
            int priority,
            int attempts,
            AllocationCycleStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.exposure = exposure;
        this.fxRate = fxRate;
        this.name = name;
        this.summary = summary;
        this.checksum = checksum;
        this.priority = priority;
        this.attempts = attempts;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getExposure() {
        return exposure;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getPriority() {
        return priority;
    }

    public int getAttempts() {
        return attempts;
    }

    public AllocationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationCycleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AllocationCycleStatus.VALIDATED || next == AllocationCycleStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == AllocationCycleStatus.PUBLISHED || next == AllocationCycleStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == AllocationCycleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AllocationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((double) startsAt * exposure * 100.0) / 100.0;
    }

    public AllocationCycle copy() {
        return new AllocationCycle(
                code,
                title,
                startsAt,
                exposure,
                fxRate,
                name,
                summary,
                checksum,
                priority,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
