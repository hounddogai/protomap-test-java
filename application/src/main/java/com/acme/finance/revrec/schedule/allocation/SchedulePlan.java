package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A schedule plan. Its code is unique within a tenant. */
public final class SchedulePlan {
    private final String code;
    private String name;
    private final List<String> tags;
    private final int graceDays;
    private final String notes;
    private int expiresAt;
    private SchedulePlanStatus status;

    public SchedulePlan(
            String code,
            String name,
            List<String> tags,
            int graceDays,
            String notes,
            int expiresAt,
            SchedulePlanStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.graceDays = graceDays;
        this.notes = notes;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getNotes() {
        return notes;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public SchedulePlanStatus getStatus() {
        return status;
    }

    public void setStatus(SchedulePlanStatus status) {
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

    public boolean canMoveTo(SchedulePlanStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SchedulePlanStatus.WARMING || next == SchedulePlanStatus.READY;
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
                return next == SchedulePlanStatus.DRAINING || next == SchedulePlanStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SchedulePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedTotal() {
        return Math.round((double) graceDays * (double) expiresAt * 100.0) / 100.0;
    }

    public SchedulePlan copy() {
        return new SchedulePlan(code, name, tags, graceDays, notes, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
