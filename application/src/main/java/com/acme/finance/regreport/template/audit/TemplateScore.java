package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.text.Text;

/** The record of a template score and its current status. */
public final class TemplateScore {
    private String code;
    private String title;
    private final double cost;
    private final int sequence;
    private final double discount;
    private double principal;
    private String source;
    private TemplateScoreStatus status;

    public TemplateScore(
            String code,
            String title,
            double cost,
            int sequence,
            double discount,
            double principal,
            String source,
            TemplateScoreStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.sequence = sequence;
        this.discount = discount;
        this.principal = principal;
        this.source = source;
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

    public double getCost() {
        return cost;
    }

    public int getSequence() {
        return sequence;
    }

    public double getDiscount() {
        return discount;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public TemplateScoreStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateScoreStatus status) {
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

    public boolean canMoveTo(TemplateScoreStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == TemplateScoreStatus.DONE || next == TemplateScoreStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedValue() {
        return Math.round(principal * discount * 100.0) / 100.0;
    }

    public TemplateScore copy() {
        return new TemplateScore(code, title, cost, sequence, discount, principal, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
