package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.text.Text;

/** A receipt template as the receipt team keeps it. */
public final class ReceiptTemplate {
    private final String code;
    private final String label;
    private int revision;
    private final double ceiling;
    private final double minimum;
    private final String counterparty;
    private final String locale;
    private final int retries;
    private final String name;
    private final double score;
    private final int quantity;
    private ReceiptTemplateStatus status;

    public ReceiptTemplate(
            String code,
            String label,
            int revision,
            double ceiling,
            double minimum,
            String counterparty,
            String locale,
            int retries,
            String name,
            double score,
            int quantity,
            ReceiptTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.ceiling = ceiling;
        this.minimum = minimum;
        this.counterparty = counterparty;
        this.locale = locale;
        this.retries = retries;
        this.name = name;
        this.score = score;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getLocale() {
        return locale;
    }

    public int getRetries() {
        return retries;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public int getQuantity() {
        return quantity;
    }

    public ReceiptTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptTemplateStatus status) {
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

    public boolean canMoveTo(ReceiptTemplateStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReceiptTemplateStatus.GRANTED;
            }
            case GRANTED -> {
                return next == ReceiptTemplateStatus.REVOKED;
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

    public void moveTo(ReceiptTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveLoad() {
        return Math.round((double) revision * minimum * 100.0) / 100.0;
    }

    public ReceiptTemplate copy() {
        return new ReceiptTemplate(
                code,
                label,
                revision,
                ceiling,
                minimum,
                counterparty,
                locale,
                retries,
                name,
                score,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
