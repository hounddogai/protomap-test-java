package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a scenario adjustment and its current status. */
public final class ScenarioAdjustment {
    private final String code;
    private String title;
    private final List<String> tags;
    private int createdAt;
    private int endsAt;
    private String label;
    private final String currency;
    private final int windowDays;
    private final double floorValue;
    private ScenarioAdjustmentStatus status;

    public ScenarioAdjustment(
            String code,
            String title,
            List<String> tags,
            int createdAt,
            int endsAt,
            String label,
            String currency,
            int windowDays,
            double floorValue,
            ScenarioAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.createdAt = createdAt;
        this.endsAt = endsAt;
        this.label = label;
        this.currency = currency;
        this.windowDays = windowDays;
        this.floorValue = floorValue;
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

    public List<String> getTags() {
        return tags;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCurrency() {
        return currency;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ScenarioAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioAdjustmentStatus status) {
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

    public boolean canMoveTo(ScenarioAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ScenarioAdjustmentStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == ScenarioAdjustmentStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "scenario adjustment", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round(floorValue * (double) windowDays * 100.0) / 100.0;
    }

    public ScenarioAdjustment copy() {
        return new ScenarioAdjustment(
                code,
                title,
                tags,
                createdAt,
                endsAt,
                label,
                currency,
                windowDays,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
