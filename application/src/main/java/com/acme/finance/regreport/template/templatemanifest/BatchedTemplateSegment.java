package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.text.Text;

/** One batched template segment, with what the planners need to act on it. */
public final class BatchedTemplateSegment {
    private final String code;
    private String name;
    private final String costCenter;
    private int limit;
    private String country;
    private final int tenorDays;
    private final String currency;
    private final String channel;
    private final int priority;
    private final double cost;
    private BatchedTemplateSegmentStatus status;

    public BatchedTemplateSegment(
            String code,
            String name,
            String costCenter,
            int limit,
            String country,
            int tenorDays,
            String currency,
            String channel,
            int priority,
            double cost,
            BatchedTemplateSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.limit = limit;
        this.country = country;
        this.tenorDays = tenorDays;
        this.currency = currency;
        this.channel = channel;
        this.priority = priority;
        this.cost = cost;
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

    public String getCostCenter() {
        return costCenter;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCurrency() {
        return currency;
    }

    public String getChannel() {
        return channel;
    }

    public int getPriority() {
        return priority;
    }

    public double getCost() {
        return cost;
    }

    public BatchedTemplateSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedTemplateSegmentStatus status) {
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

    public boolean canMoveTo(BatchedTemplateSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == BatchedTemplateSegmentStatus.REJECTED || next == BatchedTemplateSegmentStatus.WITHDRAWN;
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

    public void moveTo(BatchedTemplateSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched template segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedLoad() {
        return Math.round((double) priority * (double) limit * 100.0) / 100.0;
    }

    public BatchedTemplateSegment copy() {
        return new BatchedTemplateSegment(
                code,
                name,
                costCenter,
                limit,
                country,
                tenorDays,
                currency,
                channel,
                priority,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
