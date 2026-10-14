package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.text.Text;

/** One exposure metric, with what the planners need to act on it. */
public final class ExposureMetric {
    private final String code;
    private final String title;
    private final String phone;
    private final String costCenter;
    private final double exposure;
    private ExposureMetricStatus status;

    public ExposureMetric(
            String code,
            String title,
            String phone,
            String costCenter,
            double exposure,
            ExposureMetricStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.costCenter = costCenter;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getExposure() {
        return exposure;
    }

    public ExposureMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ExposureMetricStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return exposure;
    }

    public ExposureMetric copy() {
        return new ExposureMetric(code, title, phone, costCenter, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
