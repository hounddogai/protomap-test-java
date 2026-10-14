package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a strict schedule slot and its current status. */
public final class StrictScheduleSlot {
    private final String code;
    private final String title;
    private final double discount;
    private final String timezone;
    private final boolean approved;
    private int endsAt;
    private final double score;
    private final List<String> tags;
    private final String checksum;
    private StrictScheduleSlotStatus status;

    public StrictScheduleSlot(
            String code,
            String title,
            double discount,
            String timezone,
            boolean approved,
            int endsAt,
            double score,
            List<String> tags,
            String checksum,
            StrictScheduleSlotStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.timezone = timezone;
        this.approved = approved;
        this.endsAt = endsAt;
        this.score = score;
        this.tags = tags;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getScore() {
        return score;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getChecksum() {
        return checksum;
    }

    public StrictScheduleSlotStatus getStatus() {
        return status;
    }

    public void setStatus(StrictScheduleSlotStatus status) {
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

    public boolean canMoveTo(StrictScheduleSlotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictScheduleSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict schedule slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round(((double) endsAt + score) * 100.0) / 100.0;
    }

    public StrictScheduleSlot copy() {
        return new StrictScheduleSlot(code, title, discount, timezone, approved, endsAt, score, tags, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
