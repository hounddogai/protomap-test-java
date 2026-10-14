package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.text.Text;

/** One template snapshot, with what the planners need to act on it. */
public final class TemplateSnapshot {
    private final String code;
    private final String title;
    private int attempts;
    private final double exposure;
    private String phone;
    private String category;
    private double budget;
    private final double taxRate;
    private final String entityCode;
    private final double threshold;
    private TemplateSnapshotStatus status;

    public TemplateSnapshot(
            String code,
            String title,
            int attempts,
            double exposure,
            String phone,
            String category,
            double budget,
            double taxRate,
            String entityCode,
            double threshold,
            TemplateSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.exposure = exposure;
        this.phone = phone;
        this.category = category;
        this.budget = budget;
        this.taxRate = taxRate;
        this.entityCode = entityCode;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getExposure() {
        return exposure;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getThreshold() {
        return threshold;
    }

    public TemplateSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateSnapshotStatus status) {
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

    public boolean canMoveTo(TemplateSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TemplateSnapshotStatus.APPROVED || next == TemplateSnapshotStatus.REJECTED;
            }
            case APPROVED -> {
                return next == TemplateSnapshotStatus.REJECTED;
            }
            case REJECTED -> {
                return next == TemplateSnapshotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TemplateSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "template snapshot", code);
    }

    public double netExposure() {
        return Math.round((double) attempts * exposure * 100.0) / 100.0;
    }

    public TemplateSnapshot copy() {
        return new TemplateSnapshot(
                code,
                title,
                attempts,
                exposure,
                phone,
                category,
                budget,
                taxRate,
                entityCode,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
