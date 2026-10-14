package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.text.Text;

/** A weighted exposure template as the exposure team keeps it. */
public final class WeightedExposureTemplate {
    private String code;
    private String label;
    private int updatedAt;
    private double minimum;
    private String channel;
    private WeightedExposureTemplateStatus status;

    public WeightedExposureTemplate(
            String code,
            String label,
            int updatedAt,
            double minimum,
            String channel,
            WeightedExposureTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.minimum = minimum;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public WeightedExposureTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedExposureTemplateStatus status) {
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

    public boolean canMoveTo(WeightedExposureTemplateStatus next) {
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
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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
                return next == WeightedExposureTemplateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedExposureTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted exposure template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted exposure template", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) updatedAt - minimum) * 100.0) / 100.0;
    }

    public WeightedExposureTemplate copy() {
        return new WeightedExposureTemplate(code, label, updatedAt, minimum, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
