package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.text.Text;

/** A approval chain agreement as the approval chain team keeps it. */
public final class ApprovalChainAgreement {
    private final String code;
    private final String name;
    private int startsAt;
    private final String locale;
    private final String source;
    private final String phone;
    private final boolean approved;
    private final double threshold;
    private final String invoiceRef;
    private ApprovalChainAgreementStatus status;

    public ApprovalChainAgreement(
            String code,
            String name,
            int startsAt,
            String locale,
            String source,
            String phone,
            boolean approved,
            double threshold,
            String invoiceRef,
            ApprovalChainAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.locale = locale;
        this.source = source;
        this.phone = phone;
        this.approved = approved;
        this.threshold = threshold;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLocale() {
        return locale;
    }

    public String getSource() {
        return source;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public ApprovalChainAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainAgreementStatus status) {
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

    public boolean canMoveTo(ApprovalChainAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ApprovalChainAgreementStatus.SUSPENDED || next == ApprovalChainAgreementStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ApprovalChainAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedValue() {
        return Math.round((double) startsAt * threshold * 100.0) / 100.0;
    }

    public ApprovalChainAgreement copy() {
        return new ApprovalChainAgreement(
                code,
                name,
                startsAt,
                locale,
                source,
                phone,
                approved,
                threshold,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
