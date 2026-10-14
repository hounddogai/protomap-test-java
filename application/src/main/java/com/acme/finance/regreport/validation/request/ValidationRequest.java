package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.text.Text;

/** One validation request, with what the planners need to act on it. */
public final class ValidationRequest {
    private String code;
    private String title;
    private final int graceDays;
    private double maximum;
    private final double threshold;
    private double exposure;
    private String description;
    private final double margin;
    private final int capacity;
    private int version;
    private final double principal;
    private ValidationRequestStatus status;

    public ValidationRequest(
            String code,
            String title,
            int graceDays,
            double maximum,
            double threshold,
            double exposure,
            String description,
            double margin,
            int capacity,
            int version,
            double principal,
            ValidationRequestStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.maximum = maximum;
        this.threshold = threshold;
        this.exposure = exposure;
        this.description = description;
        this.margin = margin;
        this.capacity = capacity;
        this.version = version;
        this.principal = principal;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getMargin() {
        return margin;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getPrincipal() {
        return principal;
    }

    public ValidationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationRequestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ValidationRequestStatus.DRAINING || next == ValidationRequestStatus.STOPPED;
            }
            case READY -> {
                return next == ValidationRequestStatus.DRAINING || next == ValidationRequestStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "validation request", code);
    }

    public double weightedTotal() {
        return Math.round((margin + maximum) * 100.0) / 100.0;
    }

    public ValidationRequest copy() {
        return new ValidationRequest(
                code,
                title,
                graceDays,
                maximum,
                threshold,
                exposure,
                description,
                margin,
                capacity,
                version,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
