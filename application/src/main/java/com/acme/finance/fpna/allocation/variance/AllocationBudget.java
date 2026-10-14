package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a allocation budget and its current status. */
public final class AllocationBudget {
    private final String code;
    private final String name;
    private final boolean visible;
    private final String locale;
    private final int priority;
    private final List<String> tags;
    private int createdAt;
    private final int startsAt;
    private final String phone;
    private final boolean approved;
    private AllocationBudgetStatus status;

    public AllocationBudget(
            String code,
            String name,
            boolean visible,
            String locale,
            int priority,
            List<String> tags,
            int createdAt,
            int startsAt,
            String phone,
            boolean approved,
            AllocationBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.locale = locale;
        this.priority = priority;
        this.tags = tags;
        this.createdAt = createdAt;
        this.startsAt = startsAt;
        this.phone = phone;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLocale() {
        return locale;
    }

    public int getPriority() {
        return priority;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isApproved() {
        return approved;
    }

    public AllocationBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationBudgetStatus status) {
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

    public boolean canMoveTo(AllocationBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AllocationBudgetStatus.DRAINING;
            }
            case WARMING -> {
                return next == AllocationBudgetStatus.READY || next == AllocationBudgetStatus.STOPPED;
            }
            case READY -> {
                return next == AllocationBudgetStatus.STOPPED;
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

    public void moveTo(AllocationBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedValue() {
        return Math.round((double) priority * (double) startsAt * 100.0) / 100.0;
    }

    public AllocationBudget copy() {
        return new AllocationBudget(
                code,
                name,
                visible,
                locale,
                priority,
                tags,
                createdAt,
                startsAt,
                phone,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
