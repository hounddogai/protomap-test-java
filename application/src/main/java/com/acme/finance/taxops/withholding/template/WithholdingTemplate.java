package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.text.Text;

/** A withholding template as the withholding team keeps it. */
public final class WithholdingTemplate {
    private final String code;
    private final String name;
    private String costCenter;
    private String segment;
    private final double ceiling;
    private double amount;
    private final double score;
    private WithholdingTemplateStatus status;

    public WithholdingTemplate(
            String code,
            String name,
            String costCenter,
            String segment,
            double ceiling,
            double amount,
            double score,
            WithholdingTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.segment = segment;
        this.ceiling = ceiling;
        this.amount = amount;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getScore() {
        return score;
    }

    public WithholdingTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingTemplateStatus status) {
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

    public boolean canMoveTo(WithholdingTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WithholdingTemplateStatus.PENDING || next == WithholdingTemplateStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == WithholdingTemplateStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == WithholdingTemplateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netVolume() {
        return Math.round((amount + ceiling) * 100.0) / 100.0;
    }

    public WithholdingTemplate copy() {
        return new WithholdingTemplate(code, name, costCenter, segment, ceiling, amount, score, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
