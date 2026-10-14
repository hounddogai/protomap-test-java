package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.text.Text;

/** A pending tax return template as the tax return team keeps it. */
public final class PendingTaxReturnTemplate {
    private String code;
    private String title;
    private int limit;
    private final double weight;
    private int updatedAt;
    private PendingTaxReturnTemplateStatus status;

    public PendingTaxReturnTemplate(
            String code,
            String title,
            int limit,
            double weight,
            int updatedAt,
            PendingTaxReturnTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.weight = weight;
        this.updatedAt = updatedAt;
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

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getWeight() {
        return weight;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public PendingTaxReturnTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PendingTaxReturnTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingTaxReturnTemplateStatus next) {
        switch (status) {
            case NEW -> {
                return next == PendingTaxReturnTemplateStatus.DONE || next == PendingTaxReturnTemplateStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PendingTaxReturnTemplateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PendingTaxReturnTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending tax return template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedValue() {
        return Math.round((weight + (double) limit) * 100.0) / 100.0;
    }

    public PendingTaxReturnTemplate copy() {
        return new PendingTaxReturnTemplate(code, title, limit, weight, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
