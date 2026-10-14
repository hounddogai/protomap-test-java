package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a nexus proposal and its current status. */
public final class NexusProposal {
    private final String code;
    private final String title;
    private String fiscalPeriod;
    private String region;
    private final int sequence;
    private int batchSize;
    private final Map<String, String> attributes;
    private final int graceDays;
    private final int limit;
    private NexusProposalStatus status;

    public NexusProposal(
            String code,
            String title,
            String fiscalPeriod,
            String region,
            int sequence,
            int batchSize,
            Map<String, String> attributes,
            int graceDays,
            int limit,
            NexusProposalStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.region = region;
        this.sequence = sequence;
        this.batchSize = batchSize;
        this.attributes = attributes;
        this.graceDays = graceDays;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getSequence() {
        return sequence;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getLimit() {
        return limit;
    }

    public NexusProposalStatus getStatus() {
        return status;
    }

    public void setStatus(NexusProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NexusProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == NexusProposalStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == NexusProposalStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == NexusProposalStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(NexusProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netExposure() {
        return Math.round((double) sequence * (double) limit * 100.0) / 100.0;
    }

    public NexusProposal copy() {
        return new NexusProposal(
                code,
                title,
                fiscalPeriod,
                region,
                sequence,
                batchSize,
                attributes,
                graceDays,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
