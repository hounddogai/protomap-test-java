package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.text.Text;

/** A manual plan version bundle as the plan version team keeps it. */
public final class ManualPlanVersionBundle {
    private String code;
    private final String label;
    private final int priority;
    private double score;
    private String source;
    private String phone;
    private final boolean visible;
    private final String checksum;
    private final double weight;
    private ManualPlanVersionBundleStatus status;

    public ManualPlanVersionBundle(
            String code,
            String label,
            int priority,
            double score,
            String source,
            String phone,
            boolean visible,
            String checksum,
            double weight,
            ManualPlanVersionBundleStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.score = score;
        this.source = source;
        this.phone = phone;
        this.visible = visible;
        this.checksum = checksum;
        this.weight = weight;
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

    public int getPriority() {
        return priority;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getWeight() {
        return weight;
    }

    public ManualPlanVersionBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPlanVersionBundleStatus status) {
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

    public boolean canMoveTo(ManualPlanVersionBundleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ManualPlanVersionBundleStatus.GRANTED || next == ManualPlanVersionBundleStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ManualPlanVersionBundleStatus.EXPIRED;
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

    public void moveTo(ManualPlanVersionBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual plan version bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual plan version bundle", code);
    }

    public double netVolume() {
        return Math.round(((double) priority - weight) * 100.0) / 100.0;
    }

    public ManualPlanVersionBundle copy() {
        return new ManualPlanVersionBundle(
                code,
                label,
                priority,
                score,
                source,
                phone,
                visible,
                checksum,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
