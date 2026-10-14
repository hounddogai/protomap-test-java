package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a template allocation and its current status. */
public final class TemplateAllocation {
    private String code;
    private String title;
    private int attempts;
    private int updatedAt;
    private final int durationMinutes;
    private int createdAt;
    private final double principal;
    private final double rate;
    private final int retries;
    private TemplateAllocationStatus status;

    public TemplateAllocation(
            String code,
            String title,
            int attempts,
            int updatedAt,
            int durationMinutes,
            int createdAt,
            double principal,
            double rate,
            int retries,
            TemplateAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.updatedAt = updatedAt;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.principal = principal;
        this.rate = rate;
        this.retries = retries;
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

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getRate() {
        return rate;
    }

    public int getRetries() {
        return retries;
    }

    public TemplateAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateAllocationStatus status) {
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

    public boolean canMoveTo(TemplateAllocationStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == TemplateAllocationStatus.ACTIVE || next == TemplateAllocationStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == TemplateAllocationStatus.SUSPENDED || next == TemplateAllocationStatus.CLOSED;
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

    public void moveTo(TemplateAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "template allocation", code);
    }

    public double weightedVolume() {
        return Math.round(rate * (double) createdAt * 100.0) / 100.0;
    }

    public TemplateAllocation copy() {
        return new TemplateAllocation(
                code,
                title,
                attempts,
                updatedAt,
                durationMinutes,
                createdAt,
                principal,
                rate,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
