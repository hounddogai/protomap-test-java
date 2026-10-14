package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A fund metric as the fund team keeps it. */
public final class FundMetric {
    private final String code;
    private String name;
    private final int bookingDate;
    private final boolean archived;
    private final int retries;
    private final String phone;
    private final boolean active;
    private final double ratio;
    private int createdAt;
    private final int updatedAt;
    private final Map<String, String> attributes;
    private FundMetricStatus status;

    public FundMetric(
            String code,
            String name,
            int bookingDate,
            boolean archived,
            int retries,
            String phone,
            boolean active,
            double ratio,
            int createdAt,
            int updatedAt,
            Map<String, String> attributes,
            FundMetricStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.archived = archived;
        this.retries = retries;
        this.phone = phone;
        this.active = active;
        this.ratio = ratio;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.attributes = attributes;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getRetries() {
        return retries;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }

    public double getRatio() {
        return ratio;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public FundMetricStatus getStatus() {
        return status;
    }

    public void setStatus(FundMetricStatus status) {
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

    public boolean canMoveTo(FundMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == FundMetricStatus.IN_PROGRESS || next == FundMetricStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == FundMetricStatus.COMPLETED || next == FundMetricStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == FundMetricStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FundMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "fund metric", code);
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

    public double projectedValue() {
        return Math.round((double) bookingDate * ratio * 100.0) / 100.0;
    }

    public FundMetric copy() {
        return new FundMetric(
                code,
                name,
                bookingDate,
                archived,
                retries,
                phone,
                active,
                ratio,
                createdAt,
                updatedAt,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
