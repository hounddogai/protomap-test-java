package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.text.Text;

/** A scenario batch. Its code is unique within a tenant. */
public final class ScenarioBatch {
    private final String code;
    private String label;
    private final String costCenter;
    private int startsAt;
    private int capacity;
    private final String category;
    private double margin;
    private final int windowDays;
    private final String source;
    private ScenarioBatchStatus status;

    public ScenarioBatch(
            String code,
            String label,
            String costCenter,
            int startsAt,
            int capacity,
            String category,
            double margin,
            int windowDays,
            String source,
            ScenarioBatchStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.startsAt = startsAt;
        this.capacity = capacity;
        this.category = category;
        this.margin = margin;
        this.windowDays = windowDays;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getCategory() {
        return category;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getSource() {
        return source;
    }

    public ScenarioBatchStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioBatchStatus status) {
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

    public boolean canMoveTo(ScenarioBatchStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScenarioBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedExposure() {
        return Math.round(((double) capacity + margin) * 100.0) / 100.0;
    }

    public ScenarioBatch copy() {
        return new ScenarioBatch(
                code,
                label,
                costCenter,
                startsAt,
                capacity,
                category,
                margin,
                windowDays,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
