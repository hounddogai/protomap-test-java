package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** The record of a exposure snapshot and its current status. */
public final class ExposureSnapshot {
    private final String code;
    private final String name;
    private final double floorValue;
    private double budget;
    private String ledgerCode;
    private final double interestRate;
    private final List<String> tags;
    private final Map<String, String> attributes;
    private String label;
    private ExposureSnapshotStatus status;

    public ExposureSnapshot(
            String code,
            String name,
            double floorValue,
            double budget,
            String ledgerCode,
            double interestRate,
            List<String> tags,
            Map<String, String> attributes,
            String label,
            ExposureSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.budget = budget;
        this.ledgerCode = ledgerCode;
        this.interestRate = interestRate;
        this.tags = tags;
        this.attributes = attributes;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public ExposureSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureSnapshotStatus status) {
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

    public boolean canMoveTo(ExposureSnapshotStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ExposureSnapshotStatus.RUNNING || next == ExposureSnapshotStatus.FAILED;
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

    public void moveTo(ExposureSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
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

    public double projectedVolume() {
        return Math.round(interestRate * floorValue * 100.0) / 100.0;
    }

    public ExposureSnapshot copy() {
        return new ExposureSnapshot(
                code,
                name,
                floorValue,
                budget,
                ledgerCode,
                interestRate,
                tags,
                attributes,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
