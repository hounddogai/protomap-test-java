package com.acme.finance.revrec.schedule.item;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One tiered schedule milestone, with what the planners need to act on it. */
public final class TieredScheduleMilestone {
    private final String code;
    private final String label;
    private final String timezone;
    private final double score;
    private final String description;
    private final int bookingDate;
    private int revision;
    private final String glAccount;
    private final List<String> tags;
    private final String reviewer;
    private final double interestRate;
    private TieredScheduleMilestoneStatus status;

    public TieredScheduleMilestone(
            String code,
            String label,
            String timezone,
            double score,
            String description,
            int bookingDate,
            int revision,
            String glAccount,
            List<String> tags,
            String reviewer,
            double interestRate,
            TieredScheduleMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.score = score;
        this.description = description;
        this.bookingDate = bookingDate;
        this.revision = revision;
        this.glAccount = glAccount;
        this.tags = tags;
        this.reviewer = reviewer;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getScore() {
        return score;
    }

    public String getDescription() {
        return description;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public TieredScheduleMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(TieredScheduleMilestoneStatus status) {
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

    public boolean canMoveTo(TieredScheduleMilestoneStatus next) {
        switch (status) {
            case IDLE -> {
                return next == TieredScheduleMilestoneStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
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
                return next == TieredScheduleMilestoneStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(TieredScheduleMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered schedule milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "tiered schedule milestone", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedVolume() {
        return Math.round((interestRate + (double) bookingDate) * 100.0) / 100.0;
    }

    public TieredScheduleMilestone copy() {
        return new TieredScheduleMilestone(
                code,
                label,
                timezone,
                score,
                description,
                bookingDate,
                revision,
                glAccount,
                tags,
                reviewer,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
