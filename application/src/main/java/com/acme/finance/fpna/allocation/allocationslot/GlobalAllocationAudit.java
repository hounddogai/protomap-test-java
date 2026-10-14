package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A global allocation audit as the allocation team keeps it. */
public final class GlobalAllocationAudit {
    private final String code;
    private final String title;
    private final String name;
    private final int capacity;
    private final String category;
    private final String description;
    private int expiresAt;
    private final List<String> tags;
    private final String timezone;
    private final int durationMinutes;
    private GlobalAllocationAuditStatus status;

    public GlobalAllocationAudit(
            String code,
            String title,
            String name,
            int capacity,
            String category,
            String description,
            int expiresAt,
            List<String> tags,
            String timezone,
            int durationMinutes,
            GlobalAllocationAuditStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.capacity = capacity;
        this.category = category;
        this.description = description;
        this.expiresAt = expiresAt;
        this.tags = tags;
        this.timezone = timezone;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public GlobalAllocationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalAllocationAuditStatus status) {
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

    public boolean canMoveTo(GlobalAllocationAuditStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == GlobalAllocationAuditStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalAllocationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global allocation audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double projectedValue() {
        return Math.round(((double) durationMinutes + (double) expiresAt) * 100.0) / 100.0;
    }

    public GlobalAllocationAudit copy() {
        return new GlobalAllocationAudit(
                code,
                title,
                name,
                capacity,
                category,
                description,
                expiresAt,
                tags,
                timezone,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
