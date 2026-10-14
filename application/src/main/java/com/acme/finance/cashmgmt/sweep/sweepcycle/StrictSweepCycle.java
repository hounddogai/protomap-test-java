package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a strict sweep cycle and its current status. */
public final class StrictSweepCycle {
    private String code;
    private final String title;
    private final boolean visible;
    private final List<String> tags;
    private String label;
    private final String checksum;
    private final String category;
    private final String reviewer;
    private final boolean active;
    private final int windowDays;
    private final String phone;
    private StrictSweepCycleStatus status;

    public StrictSweepCycle(
            String code,
            String title,
            boolean visible,
            List<String> tags,
            String label,
            String checksum,
            String category,
            String reviewer,
            boolean active,
            int windowDays,
            String phone,
            StrictSweepCycleStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.tags = tags;
        this.label = label;
        this.checksum = checksum;
        this.category = category;
        this.reviewer = reviewer;
        this.active = active;
        this.windowDays = windowDays;
        this.phone = phone;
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

    public boolean isVisible() {
        return visible;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCategory() {
        return category;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isActive() {
        return active;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getPhone() {
        return phone;
    }

    public StrictSweepCycleStatus getStatus() {
        return status;
    }

    public void setStatus(StrictSweepCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictSweepCycleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == StrictSweepCycleStatus.RESOLVED || next == StrictSweepCycleStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == StrictSweepCycleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StrictSweepCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict sweep cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "strict sweep cycle", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) windowDays;
    }

    public StrictSweepCycle copy() {
        return new StrictSweepCycle(
                code,
                title,
                visible,
                tags,
                label,
                checksum,
                category,
                reviewer,
                active,
                windowDays,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
