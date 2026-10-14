package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a schedule policy and its current status. */
public final class SchedulePolicy {
    private String code;
    private final String name;
    private int startsAt;
    private final String phone;
    private final List<String> tags;
    private SchedulePolicyStatus status;

    public SchedulePolicy(
            String code,
            String name,
            int startsAt,
            String phone,
            List<String> tags,
            SchedulePolicyStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.phone = phone;
        this.tags = tags;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getPhone() {
        return phone;
    }

    public List<String> getTags() {
        return tags;
    }

    public SchedulePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(SchedulePolicyStatus status) {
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

    public boolean canMoveTo(SchedulePolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SchedulePolicyStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == SchedulePolicyStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SchedulePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) startsAt;
    }

    public SchedulePolicy copy() {
        return new SchedulePolicy(code, name, startsAt, phone, tags, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
