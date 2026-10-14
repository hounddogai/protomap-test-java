package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** A period close schedule. Its code is unique within a tenant. */
public final class PeriodCloseSchedule {
    private String code;
    private String name;
    private final List<String> tags;
    private double amount;
    private final boolean approved;
    private String description;
    private int createdAt;
    private final boolean archived;
    private final int bookingDate;
    private final Map<String, String> attributes;
    private final double cost;
    private PeriodCloseScheduleStatus status;

    public PeriodCloseSchedule(
            String code,
            String name,
            List<String> tags,
            double amount,
            boolean approved,
            String description,
            int createdAt,
            boolean archived,
            int bookingDate,
            Map<String, String> attributes,
            double cost,
            PeriodCloseScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.amount = amount;
        this.approved = approved;
        this.description = description;
        this.createdAt = createdAt;
        this.archived = archived;
        this.bookingDate = bookingDate;
        this.attributes = attributes;
        this.cost = cost;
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

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getCost() {
        return cost;
    }

    public PeriodCloseScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseScheduleStatus status) {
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

    public boolean canMoveTo(PeriodCloseScheduleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PeriodCloseScheduleStatus.VALIDATED || next == PeriodCloseScheduleStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PeriodCloseScheduleStatus.PUBLISHED || next == PeriodCloseScheduleStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PeriodCloseScheduleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double weightedExposure() {
        return Math.round((cost - (double) createdAt) * 100.0) / 100.0;
    }

    public PeriodCloseSchedule copy() {
        return new PeriodCloseSchedule(
                code,
                name,
                tags,
                amount,
                approved,
                description,
                createdAt,
                archived,
                bookingDate,
                attributes,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
