package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.text.Text;

/** A standalone price milestone. Its code is unique within a tenant. */
public final class StandalonePriceMilestone {
    private final String code;
    private final String title;
    private int revision;
    private final double exposure;
    private final double budget;
    private final int sequence;
    private int endsAt;
    private final int startsAt;
    private final int durationMinutes;
    private StandalonePriceMilestoneStatus status;

    public StandalonePriceMilestone(
            String code,
            String title,
            int revision,
            double exposure,
            double budget,
            int sequence,
            int endsAt,
            int startsAt,
            int durationMinutes,
            StandalonePriceMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.exposure = exposure;
        this.budget = budget;
        this.sequence = sequence;
        this.endsAt = endsAt;
        this.startsAt = startsAt;
        this.durationMinutes = durationMinutes;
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

    public double getExposure() {
        return exposure;
    }

    public double getBudget() {
        return budget;
    }

    public int getSequence() {
        return sequence;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public StandalonePriceMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceMilestoneStatus status) {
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

    public boolean canMoveTo(StandalonePriceMilestoneStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StandalonePriceMilestoneStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == StandalonePriceMilestoneStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == StandalonePriceMilestoneStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) durationMinutes + budget) * 100.0) / 100.0;
    }

    public StandalonePriceMilestone copy() {
        return new StandalonePriceMilestone(
                code,
                title,
                revision,
                exposure,
                budget,
                sequence,
                endsAt,
                startsAt,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
