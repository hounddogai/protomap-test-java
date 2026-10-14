package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.text.Text;

/** A pending amortization template. Its code is unique within a tenant. */
public final class PendingAmortizationTemplate {
    private final String code;
    private final String title;
    private final double budget;
    private int version;
    private final double ratio;
    private final double exposure;
    private PendingAmortizationTemplateStatus status;

    public PendingAmortizationTemplate(
            String code,
            String title,
            double budget,
            int version,
            double ratio,
            double exposure,
            PendingAmortizationTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.version = version;
        this.ratio = ratio;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRatio() {
        return ratio;
    }

    public double getExposure() {
        return exposure;
    }

    public PendingAmortizationTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PendingAmortizationTemplateStatus status) {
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

    public boolean canMoveTo(PendingAmortizationTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PendingAmortizationTemplateStatus.ACTIVE || next == PendingAmortizationTemplateStatus.CLOSED;
            }
            case PENDING -> {
                return next == PendingAmortizationTemplateStatus.ACTIVE || next == PendingAmortizationTemplateStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == PendingAmortizationTemplateStatus.SUSPENDED || next == PendingAmortizationTemplateStatus.CLOSED;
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

    public void moveTo(PendingAmortizationTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending amortization template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netExposure() {
        return Math.round((double) version * ratio * 100.0) / 100.0;
    }

    public PendingAmortizationTemplate copy() {
        return new PendingAmortizationTemplate(code, title, budget, version, ratio, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
