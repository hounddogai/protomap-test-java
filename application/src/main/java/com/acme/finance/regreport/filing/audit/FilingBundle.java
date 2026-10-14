package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A filing bundle. Its code is unique within a tenant. */
public final class FilingBundle {
    private final String code;
    private final String name;
    private final int priority;
    private final List<String> tags;
    private final String costCenter;
    private final double fxRate;
    private final String description;
    private FilingBundleStatus status;

    public FilingBundle(
            String code,
            String name,
            int priority,
            List<String> tags,
            String costCenter,
            double fxRate,
            String description,
            FilingBundleStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.tags = tags;
        this.costCenter = costCenter;
        this.fxRate = fxRate;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getDescription() {
        return description;
    }

    public FilingBundleStatus getStatus() {
        return status;
    }

    public void setStatus(FilingBundleStatus status) {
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

    public boolean canMoveTo(FilingBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FilingBundleStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FilingBundleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedVolume() {
        return Math.round(((double) priority - fxRate) * 100.0) / 100.0;
    }

    public FilingBundle copy() {
        return new FilingBundle(code, name, priority, tags, costCenter, fxRate, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
