package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One remeasurement cycle, with what the planners need to act on it. */
public final class RemeasurementCycle {
    private final String code;
    private final String name;
    private final double budget;
    private final List<String> tags;
    private final double ceiling;
    private final String contactEmail;
    private final String source;
    private final int capacity;
    private final double floorValue;
    private final double rate;
    private final String externalRef;
    private RemeasurementCycleStatus status;

    public RemeasurementCycle(
            String code,
            String name,
            double budget,
            List<String> tags,
            double ceiling,
            String contactEmail,
            String source,
            int capacity,
            double floorValue,
            double rate,
            String externalRef,
            RemeasurementCycleStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.tags = tags;
        this.ceiling = ceiling;
        this.contactEmail = contactEmail;
        this.source = source;
        this.capacity = capacity;
        this.floorValue = floorValue;
        this.rate = rate;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getSource() {
        return source;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getRate() {
        return rate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public RemeasurementCycleStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementCycleStatus status) {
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

    public boolean canMoveTo(RemeasurementCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RemeasurementCycleStatus.WITHDRAWN;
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

    public void moveTo(RemeasurementCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double weightedVolume() {
        return Math.round(floorValue * budget * 100.0) / 100.0;
    }

    public RemeasurementCycle copy() {
        return new RemeasurementCycle(
                code,
                name,
                budget,
                tags,
                ceiling,
                contactEmail,
                source,
                capacity,
                floorValue,
                rate,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
