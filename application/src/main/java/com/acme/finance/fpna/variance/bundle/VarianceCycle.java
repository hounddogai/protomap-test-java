package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.text.Text;

/** A variance cycle as the variance team keeps it. */
public final class VarianceCycle {
    private String code;
    private String title;
    private String externalRef;
    private final String name;
    private final String invoiceRef;
    private final double score;
    private final double discount;
    private VarianceCycleStatus status;

    public VarianceCycle(
            String code,
            String title,
            String externalRef,
            String name,
            String invoiceRef,
            double score,
            double discount,
            VarianceCycleStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.score = score;
        this.discount = discount;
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

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getName() {
        return name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getScore() {
        return score;
    }

    public double getDiscount() {
        return discount;
    }

    public VarianceCycleStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceCycleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == VarianceCycleStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == VarianceCycleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(VarianceCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netLoad() {
        return Math.round((score + discount) * 100.0) / 100.0;
    }

    public VarianceCycle copy() {
        return new VarianceCycle(code, title, externalRef, name, invoiceRef, score, discount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
