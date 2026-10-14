package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A capped schedule quota. Its code is unique within a tenant. */
public final class CappedScheduleQuota {
    private String code;
    private String title;
    private final double principal;
    private final Map<String, String> attributes;
    private int createdAt;
    private final double threshold;
    private int capacity;
    private CappedScheduleQuotaStatus status;

    public CappedScheduleQuota(
            String code,
            String title,
            double principal,
            Map<String, String> attributes,
            int createdAt,
            double threshold,
            int capacity,
            CappedScheduleQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.attributes = attributes;
        this.createdAt = createdAt;
        this.threshold = threshold;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrincipal() {
        return principal;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public CappedScheduleQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(CappedScheduleQuotaStatus status) {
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

    public boolean canMoveTo(CappedScheduleQuotaStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CappedScheduleQuotaStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedScheduleQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped schedule quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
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

    public double adjustedValue() {
        return Math.round((double) createdAt * (double) capacity * 100.0) / 100.0;
    }

    public CappedScheduleQuota copy() {
        return new CappedScheduleQuota(code, title, principal, attributes, createdAt, threshold, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
