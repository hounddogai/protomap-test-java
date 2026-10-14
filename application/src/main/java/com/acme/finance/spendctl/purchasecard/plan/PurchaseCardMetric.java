package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.text.Text;

/** A purchase card metric. Its code is unique within a tenant. */
public final class PurchaseCardMetric {
    private final String code;
    private String label;
    private int sequence;
    private final String glAccount;
    private String checksum;
    private final String unit;
    private final String externalRef;
    private PurchaseCardMetricStatus status;

    public PurchaseCardMetric(
            String code,
            String label,
            int sequence,
            String glAccount,
            String checksum,
            String unit,
            String externalRef,
            PurchaseCardMetricStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.glAccount = glAccount;
        this.checksum = checksum;
        this.unit = unit;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getUnit() {
        return unit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PurchaseCardMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardMetricStatus status) {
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

    public boolean canMoveTo(PurchaseCardMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PurchaseCardMetricStatus.GRANTED || next == PurchaseCardMetricStatus.REVOKED;
            }
            case GRANTED -> {
                return next == PurchaseCardMetricStatus.REVOKED || next == PurchaseCardMetricStatus.EXPIRED;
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

    public void moveTo(PurchaseCardMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public PurchaseCardMetric copy() {
        return new PurchaseCardMetric(code, label, sequence, glAccount, checksum, unit, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
