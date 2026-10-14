package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.text.Text;

/** One limit breach quota, with what the planners need to act on it. */
public final class LimitBreachQuota {
    private final String code;
    private String title;
    private final double cost;
    private int capacity;
    private String segment;
    private final double exposure;
    private String checksum;
    private LimitBreachQuotaStatus status;

    public LimitBreachQuota(
            String code,
            String title,
            double cost,
            int capacity,
            String segment,
            double exposure,
            String checksum,
            LimitBreachQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.capacity = capacity;
        this.segment = segment;
        this.exposure = exposure;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCost() {
        return cost;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getExposure() {
        return exposure;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public LimitBreachQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LimitBreachQuotaStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "limit breach quota", code);
    }

    public double projectedVolume() {
        return Math.round((exposure + (double) capacity) * 100.0) / 100.0;
    }

    public LimitBreachQuota copy() {
        return new LimitBreachQuota(code, title, cost, capacity, segment, exposure, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
