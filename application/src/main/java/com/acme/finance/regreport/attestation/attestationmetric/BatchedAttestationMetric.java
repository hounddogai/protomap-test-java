package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.text.Text;

/** A batched attestation metric. Its code is unique within a tenant. */
public final class BatchedAttestationMetric {
    private final String code;
    private String label;
    private final int priority;
    private final String invoiceRef;
    private final double ceiling;
    private String fiscalPeriod;
    private final String phone;
    private final double ratio;
    private double interestRate;
    private final String summary;
    private BatchedAttestationMetricStatus status;

    public BatchedAttestationMetric(
            String code,
            String label,
            int priority,
            String invoiceRef,
            double ceiling,
            String fiscalPeriod,
            String phone,
            double ratio,
            double interestRate,
            String summary,
            BatchedAttestationMetricStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.invoiceRef = invoiceRef;
        this.ceiling = ceiling;
        this.fiscalPeriod = fiscalPeriod;
        this.phone = phone;
        this.ratio = ratio;
        this.interestRate = interestRate;
        this.summary = summary;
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

    public int getPriority() {
        return priority;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getPhone() {
        return phone;
    }

    public double getRatio() {
        return ratio;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getSummary() {
        return summary;
    }

    public BatchedAttestationMetricStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedAttestationMetricStatus status) {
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

    public boolean canMoveTo(BatchedAttestationMetricStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == BatchedAttestationMetricStatus.DONE || next == BatchedAttestationMetricStatus.FAILED;
            }
            case RUNNING -> {
                return next == BatchedAttestationMetricStatus.FAILED;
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

    public void moveTo(BatchedAttestationMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched attestation metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched attestation metric", code);
    }

    public double weightedLoad() {
        return Math.round(ceiling * ratio * 100.0) / 100.0;
    }

    public BatchedAttestationMetric copy() {
        return new BatchedAttestationMetric(
                code,
                label,
                priority,
                invoiceRef,
                ceiling,
                fiscalPeriod,
                phone,
                ratio,
                interestRate,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
