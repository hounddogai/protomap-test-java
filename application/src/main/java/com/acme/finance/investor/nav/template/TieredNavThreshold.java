package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One tiered nav threshold, with what the planners need to act on it. */
public final class TieredNavThreshold {
    private final String code;
    private String name;
    private int batchSize;
    private final double cost;
    private final Map<String, String> attributes;
    private int revision;
    private final int valueDate;
    private final double discount;
    private TieredNavThresholdStatus status;

    public TieredNavThreshold(
            String code,
            String name,
            int batchSize,
            double cost,
            Map<String, String> attributes,
            int revision,
            int valueDate,
            double discount,
            TieredNavThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.cost = cost;
        this.attributes = attributes;
        this.revision = revision;
        this.valueDate = valueDate;
        this.discount = discount;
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

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getCost() {
        return cost;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getDiscount() {
        return discount;
    }

    public TieredNavThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(TieredNavThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredNavThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TieredNavThresholdStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == TieredNavThresholdStatus.ACTIVE || next == TieredNavThresholdStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == TieredNavThresholdStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(TieredNavThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered nav threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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

    public double weightedVolume() {
        return Math.round(((double) revision - (double) batchSize) * 100.0) / 100.0;
    }

    public TieredNavThreshold copy() {
        return new TieredNavThreshold(code, name, batchSize, cost, attributes, revision, valueDate, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
