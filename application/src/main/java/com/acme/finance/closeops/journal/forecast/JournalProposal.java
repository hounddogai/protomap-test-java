package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.text.Text;

/** The record of a journal proposal and its current status. */
public final class JournalProposal {
    private String code;
    private final String title;
    private final String invoiceRef;
    private String description;
    private final String region;
    private final String glAccount;
    private int priority;
    private final boolean pinned;
    private int limit;
    private final String externalRef;
    private JournalProposalStatus status;

    public JournalProposal(
            String code,
            String title,
            String invoiceRef,
            String description,
            String region,
            String glAccount,
            int priority,
            boolean pinned,
            int limit,
            String externalRef,
            JournalProposalStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.description = description;
        this.region = region;
        this.glAccount = glAccount;
        this.priority = priority;
        this.pinned = pinned;
        this.limit = limit;
        this.externalRef = externalRef;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRegion() {
        return region;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public JournalProposalStatus getStatus() {
        return status;
    }

    public void setStatus(JournalProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalProposalStatus next) {
        switch (status) {
            case IDLE -> {
                return next == JournalProposalStatus.WARMING || next == JournalProposalStatus.READY;
            }
            case WARMING -> {
                return next == JournalProposalStatus.DRAINING || next == JournalProposalStatus.STOPPED;
            }
            case READY -> {
                return next == JournalProposalStatus.STOPPED;
            }
            case DRAINING -> {
                return next == JournalProposalStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(JournalProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "journal proposal", code);
    }

    public double netVolume() {
        return Math.round(((double) limit + (double) priority) * 100.0) / 100.0;
    }

    public JournalProposal copy() {
        return new JournalProposal(
                code,
                title,
                invoiceRef,
                description,
                region,
                glAccount,
                priority,
                pinned,
                limit,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
