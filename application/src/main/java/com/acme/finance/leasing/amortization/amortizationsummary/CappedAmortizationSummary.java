package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.text.Text;

/** The record of a capped amortization summary and its current status. */
public final class CappedAmortizationSummary {
    private String code;
    private String title;
    private String summary;
    private int version;
    private String invoiceRef;
    private final String description;
    private final double approvalLimit;
    private final String label;
    private final int graceDays;
    private final String source;
    private final String glAccount;
    private CappedAmortizationSummaryStatus status;

    public CappedAmortizationSummary(
            String code,
            String title,
            String summary,
            int version,
            String invoiceRef,
            String description,
            double approvalLimit,
            String label,
            int graceDays,
            String source,
            String glAccount,
            CappedAmortizationSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.version = version;
        this.invoiceRef = invoiceRef;
        this.description = description;
        this.approvalLimit = approvalLimit;
        this.label = label;
        this.graceDays = graceDays;
        this.source = source;
        this.glAccount = glAccount;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getDescription() {
        return description;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSource() {
        return source;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public CappedAmortizationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAmortizationSummaryStatus status) {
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

    public boolean canMoveTo(CappedAmortizationSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CappedAmortizationSummaryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedAmortizationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped amortization summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped amortization summary", code);
    }

    public double netTotal() {
        return Math.round((approvalLimit + (double) version) * 100.0) / 100.0;
    }

    public CappedAmortizationSummary copy() {
        return new CappedAmortizationSummary(
                code,
                title,
                summary,
                version,
                invoiceRef,
                description,
                approvalLimit,
                label,
                graceDays,
                source,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
