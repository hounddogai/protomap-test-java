package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One regional scenario proposal, with what the planners need to act on it. */
public final class RegionalScenarioProposal {
    private String code;
    private final String title;
    private final int tenorDays;
    private final Map<String, String> attributes;
    private final String country;
    private final int capacity;
    private final String invoiceRef;
    private final double amount;
    private RegionalScenarioProposalStatus status;

    public RegionalScenarioProposal(
            String code,
            String title,
            int tenorDays,
            Map<String, String> attributes,
            String country,
            int capacity,
            String invoiceRef,
            double amount,
            RegionalScenarioProposalStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.attributes = attributes;
        this.country = country;
        this.capacity = capacity;
        this.invoiceRef = invoiceRef;
        this.amount = amount;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCountry() {
        return country;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getAmount() {
        return amount;
    }

    public RegionalScenarioProposalStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalScenarioProposalStatus status) {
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

    public boolean canMoveTo(RegionalScenarioProposalStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RegionalScenarioProposalStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RegionalScenarioProposalStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalScenarioProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional scenario proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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

    public double weightedVolume() {
        return Math.round((amount - (double) capacity) * 100.0) / 100.0;
    }

    public RegionalScenarioProposal copy() {
        return new RegionalScenarioProposal(
                code,
                title,
                tenorDays,
                attributes,
                country,
                capacity,
                invoiceRef,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
