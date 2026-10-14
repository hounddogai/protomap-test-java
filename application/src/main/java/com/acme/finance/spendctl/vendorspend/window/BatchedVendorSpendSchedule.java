package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One batched vendor spend schedule, with what the planners need to act on it. */
public final class BatchedVendorSpendSchedule {
    private String code;
    private String name;
    private int expiresAt;
    private final double floorValue;
    private final double margin;
    private double exposure;
    private final Map<String, String> attributes;
    private final int windowDays;
    private final int priority;
    private final String contactEmail;
    private final double interestRate;
    private BatchedVendorSpendScheduleStatus status;

    public BatchedVendorSpendSchedule(
            String code,
            String name,
            int expiresAt,
            double floorValue,
            double margin,
            double exposure,
            Map<String, String> attributes,
            int windowDays,
            int priority,
            String contactEmail,
            double interestRate,
            BatchedVendorSpendScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.floorValue = floorValue;
        this.margin = margin;
        this.exposure = exposure;
        this.attributes = attributes;
        this.windowDays = windowDays;
        this.priority = priority;
        this.contactEmail = contactEmail;
        this.interestRate = interestRate;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getMargin() {
        return margin;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getPriority() {
        return priority;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public BatchedVendorSpendScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedVendorSpendScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedVendorSpendScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == BatchedVendorSpendScheduleStatus.IN_PROGRESS || next == BatchedVendorSpendScheduleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == BatchedVendorSpendScheduleStatus.COMPLETED || next == BatchedVendorSpendScheduleStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == BatchedVendorSpendScheduleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BatchedVendorSpendScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched vendor spend schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched vendor spend schedule", code);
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

    public double effectiveValue() {
        return Math.round(((double) priority + margin) * 100.0) / 100.0;
    }

    public BatchedVendorSpendSchedule copy() {
        return new BatchedVendorSpendSchedule(
                code,
                name,
                expiresAt,
                floorValue,
                margin,
                exposure,
                attributes,
                windowDays,
                priority,
                contactEmail,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
