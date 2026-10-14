package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A allocation proposal. Its code is unique within a tenant. */
public final class AllocationProposal {
    private String code;
    private String name;
    private final String externalRef;
    private final boolean active;
    private int version;
    private final List<String> tags;
    private String invoiceRef;
    private final double ceiling;
    private final String counterparty;
    private final double approvalLimit;
    private final String source;
    private AllocationProposalStatus status;

    public AllocationProposal(
            String code,
            String name,
            String externalRef,
            boolean active,
            int version,
            List<String> tags,
            String invoiceRef,
            double ceiling,
            String counterparty,
            double approvalLimit,
            String source,
            AllocationProposalStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.active = active;
        this.version = version;
        this.tags = tags;
        this.invoiceRef = invoiceRef;
        this.ceiling = ceiling;
        this.counterparty = counterparty;
        this.approvalLimit = approvalLimit;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isActive() {
        return active;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getSource() {
        return source;
    }

    public AllocationProposalStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationProposalStatus status) {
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

    public boolean canMoveTo(AllocationProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AllocationProposalStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AllocationProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveTotal() {
        return Math.round((double) version * approvalLimit * 100.0) / 100.0;
    }

    public AllocationProposal copy() {
        return new AllocationProposal(
                code,
                name,
                externalRef,
                active,
                version,
                tags,
                invoiceRef,
                ceiling,
                counterparty,
                approvalLimit,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
